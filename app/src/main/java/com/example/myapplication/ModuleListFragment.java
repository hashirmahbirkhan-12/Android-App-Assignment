package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ModuleListFragment extends Fragment implements ModuleAdapter.Listener {

    private static final String ARG_FAV = "favorites_only";

    private boolean favoritesOnly;
    private DBHelper db;
    private ModuleAdapter adapter;
    private TextView tvEmpty;
    private final List<Module> data = new ArrayList<>();

    public static ModuleListFragment newInstance(boolean favoritesOnly) {
        ModuleListFragment f = new ModuleListFragment();
        Bundle b = new Bundle();
        b.putBoolean(ARG_FAV, favoritesOnly);
        f.setArguments(b);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_module_list, container, false);
        favoritesOnly = requireArguments().getBoolean(ARG_FAV);
        db = new DBHelper(requireContext());

        RecyclerView rv = v.findViewById(R.id.recyclerView);
        tvEmpty = v.findViewById(R.id.tvEmpty);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new ModuleAdapter(data, this);
        rv.setAdapter(adapter);
        reload();
        return v;
    }

    public void reload() {
        if (adapter == null) return;
        data.clear();
        data.addAll(db.getAll(favoritesOnly));
        adapter.notifyDataSetChanged();
        tvEmpty.setVisibility(data.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void refreshAllTabs() {
        ((HomeActivity) requireActivity()).refreshAll();
    }

    @Override
    public void onEdit(Module m) {
        ModuleDialog.show(requireContext(), m, db, this::refreshAllTabs);
    }

    @Override
    public void onDelete(Module m) {
        db.delete(m.getId());
        refreshAllTabs();
    }

    @Override
    public void onToggleFavorite(Module m) {
        db.setFavorite(m.getId(), !m.isFavorite());
        refreshAllTabs();
    }
}