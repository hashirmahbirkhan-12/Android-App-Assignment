package com.example.myapplication;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ModuleAdapter extends RecyclerView.Adapter<ModuleAdapter.VH> {

    public interface Listener {
        void onEdit(Module module);
        void onDelete(Module module);
        void onToggleFavorite(Module module);
    }

    private final List<Module> modules;
    private final Listener listener;

    public ModuleAdapter(List<Module> modules, Listener listener) {
        this.modules = modules;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_module, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Module m = modules.get(position);
        h.tvTitle.setText(m.getTitle());
        h.tvDesc.setText(m.getDescription());
        h.tvStar.setVisibility(m.isFavorite() ? View.VISIBLE : View.GONE);


        h.itemView.setOnClickListener(v ->
                Toast.makeText(v.getContext(), "Opened: " + m.getTitle(),
                        Toast.LENGTH_SHORT).show());


        h.itemView.setOnCreateContextMenuListener((menu, v, info) -> {
            menu.setHeaderTitle(m.getTitle());
            menu.add(0, 1, 0, "Edit").setOnMenuItemClickListener(item -> {
                listener.onEdit(m);
                return true;
            });
            menu.add(0, 2, 1, "Delete").setOnMenuItemClickListener(item -> {
                listener.onDelete(m);
                return true;
            });
        });


        h.btnMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(v.getContext(), v);
            popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.popup_favorite) {
                    listener.onToggleFavorite(m);
                    return true;
                } else if (id == R.id.popup_share) {
                    Intent send = new Intent(Intent.ACTION_SEND);
                    send.setType("text/plain");
                    send.putExtra(Intent.EXTRA_TEXT, m.getTitle() + ": " + m.getDescription());
                    v.getContext().startActivity(Intent.createChooser(send, "Share via"));
                    return true;
                }
                return false;
            });
            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return modules.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDesc, tvStar;
        ImageButton btnMore;

        VH(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDesc = itemView.findViewById(R.id.tvDesc);
            tvStar = itemView.findViewById(R.id.tvStar);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
    }
}