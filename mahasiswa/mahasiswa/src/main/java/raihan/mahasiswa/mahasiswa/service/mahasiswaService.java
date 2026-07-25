package raihan.mahasiswa.mahasiswa.service;

import java.util.List;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import raihan.mahasiswa.mahasiswa.model.modelMahasiswa;
import raihan.mahasiswa.mahasiswa.repository.mahasiswaRepository;

@Service
public class mahasiswaService {

    @Autowired
    private mahasiswaRepository mahasiswaRepository;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    // Ambil semua data mahasiswa
    public List<modelMahasiswa> getAllMahasiswa() {
        return mahasiswaRepository.findAll();
    }

    // Ambil mahasiswa berdasarkan id
    public modelMahasiswa getMahasiswaById(Long id) {
        return mahasiswaRepository.findById(id).orElse(null);
    }

    // Tambah mahasiswa
    public modelMahasiswa createMahasiswa(modelMahasiswa mahasiswa) {

        modelMahasiswa savedMahasiswa =
                mahasiswaRepository.save(mahasiswa);

        rabbitTemplate.convertAndSend(
                "mahasiswaQueue",
                "Mahasiswa baru ditambahkan: " + mahasiswa.getNama()
        );

        return savedMahasiswa;
    }

    // Update mahasiswa
    public modelMahasiswa updateMahasiswa(Long id, modelMahasiswa mahasiswaBaru) {

        modelMahasiswa mahasiswa =
                mahasiswaRepository.findById(id).orElse(null);

        if (mahasiswa != null) {

            mahasiswa.setNama(mahasiswaBaru.getNama());
            mahasiswa.setNim(mahasiswaBaru.getNim());
            mahasiswa.setKelas(mahasiswaBaru.getKelas());

            return mahasiswaRepository.save(mahasiswa);
        }

        return null;
    }

    // Hapus mahasiswa
    public void deleteMahasiswa(Long id) {
        mahasiswaRepository.deleteById(id);
    }
}