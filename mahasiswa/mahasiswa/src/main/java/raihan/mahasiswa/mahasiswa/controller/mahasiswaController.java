package raihan.mahasiswa.mahasiswa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import raihan.mahasiswa.mahasiswa.model.modelMahasiswa;
import raihan.mahasiswa.mahasiswa.service.mahasiswaService;

@RestController
@RequestMapping("/api/mahasiswa")
public class mahasiswaController {

    @Autowired
    private mahasiswaService mahasiswaService;

    // GET semua mahasiswa
    @GetMapping
    public List<modelMahasiswa> getAllMahasiswa() {
        return mahasiswaService.getAllMahasiswa();
    }

    // GET mahasiswa berdasarkan id
    @GetMapping("/{id}")
    public ResponseEntity<modelMahasiswa> getMahasiswaById(@PathVariable Long id) {

        modelMahasiswa mahasiswa = mahasiswaService.getMahasiswaById(id);

        return mahasiswa != null
                ? ResponseEntity.ok(mahasiswa)
                : ResponseEntity.notFound().build();
    }

    // POST tambah mahasiswa
    @PostMapping
    public modelMahasiswa createMahasiswa(@RequestBody modelMahasiswa mahasiswa) {
        return mahasiswaService.createMahasiswa(mahasiswa);
    }

    // PUT update mahasiswa
    @PutMapping("/{id}")
    public ResponseEntity<modelMahasiswa> updateMahasiswa(
            @PathVariable Long id,
            @RequestBody modelMahasiswa mahasiswa) {

        modelMahasiswa updatedMahasiswa =
                mahasiswaService.updateMahasiswa(id, mahasiswa);

        return updatedMahasiswa != null
                ? ResponseEntity.ok(updatedMahasiswa)
                : ResponseEntity.notFound().build();
    }

    // DELETE mahasiswa
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMahasiswa(@PathVariable Long id) {

        mahasiswaService.deleteMahasiswa(id);

        return ResponseEntity.ok().build();
    }
}