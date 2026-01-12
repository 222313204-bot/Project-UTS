package com.example.project.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.project.R;
import com.example.project.model.Jadwal;
import com.example.project.ui.FormJadwalActivity; // Import ini sangat penting
import java.util.List;

public class JadwalAdapter extends RecyclerView.Adapter<JadwalAdapter.JadwalViewHolder> {

    private List<Jadwal> jadwalList;

    public JadwalAdapter(List<Jadwal> jadwalList) {
        this.jadwalList = jadwalList;
    }

    @NonNull
    @Override
    public JadwalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_jadwal, parent, false);
        return new JadwalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JadwalViewHolder holder, int position) {
        Jadwal jadwal = jadwalList.get(position);
        Context context = holder.itemView.getContext();

        // KOREKSI: Sesuaikan nama getter dengan yang ada di model Jadwal.java Anda
        holder.tvNamaMatkul.setText(jadwal.getNamaMatkul()); // Menggunakan getNamaMatkul
        holder.tvDosen.setText("Dosen: " + jadwal.getNamaDosen());

        String waktu = "🕒 " + jadwal.getHari() + ", " + jadwal.getJamMulai() + " - " + jadwal.getJamSelesai();
        holder.tvJam.setText(waktu);

        // KOREKSI: Menggunakan getRuangan() sesuai model
        holder.tvRuangan.setText("📍 Ruangan: " + jadwal.getRuangan() + " (Kelas: " + jadwal.getKelas() + ")");

        // FUNGSI KLIK: Untuk mengedit data
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, FormJadwalActivity.class);
            intent.putExtra("MODE", "EDIT"); // Beritahu form bahwa ini mode edit
            intent.putExtra("DATA_JADWAL", jadwal); // Kirim objek jadwal
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return (jadwalList != null) ? jadwalList.size() : 0;
    }

    public static class JadwalViewHolder extends RecyclerView.ViewHolder {
        TextView tvNamaMatkul, tvDosen, tvJam, tvRuangan;

        public JadwalViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNamaMatkul = itemView.findViewById(R.id.tvNamaMatkul);
            tvDosen = itemView.findViewById(R.id.tvDosen);
            tvJam = itemView.findViewById(R.id.tvJam);
            tvRuangan = itemView.findViewById(R.id.tvRuangan);
        }
    }
}