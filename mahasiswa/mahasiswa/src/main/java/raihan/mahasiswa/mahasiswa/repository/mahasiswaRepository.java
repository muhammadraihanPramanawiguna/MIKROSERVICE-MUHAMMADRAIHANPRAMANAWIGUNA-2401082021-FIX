package raihan.mahasiswa.mahasiswa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import raihan.mahasiswa.mahasiswa.model.modelMahasiswa;
@Repository
public interface mahasiswaRepository extends JpaRepository<modelMahasiswa, Long> {

}
