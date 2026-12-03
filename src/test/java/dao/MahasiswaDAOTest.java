package dao;

import model.ModelMahasiswa;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MahasiswaDAOTest {

    @Test
    public void testDatabaseConnectionAndCRUD() {
        MahasiswaDAO dao = new MahasiswaDAO();

        // 1. Simpan mahasiswa uji coba
        ModelMahasiswa mhs = new ModelMahasiswa("50423376", "Diaz Test", "3IA01");
        dao.simpan(mhs);
        assertTrue(mhs.getId() > 0, "ID harus terisi setelah disimpan");

        int id = mhs.getId();

        // 2. Ambil data
        List<ModelMahasiswa> list = dao.getAll();
        assertNotNull(list);
        boolean found = list.stream().anyMatch(m -> m.getId() == id && m.getNpm().equals("50423376"));
        assertTrue(found, "Mahasiswa yang baru disimpan harus ditemukan");

        // 3. Update data
        mhs.setNama("Diaz Updated");
        dao.update(mhs);

        List<ModelMahasiswa> updatedList = dao.getAll();
        ModelMahasiswa updated = updatedList.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
        assertNotNull(updated);
        assertEquals("Diaz Updated", updated.getNama());

        // 4. Hapus data
        dao.hapus(id);

        List<ModelMahasiswa> afterDeleteList = dao.getAll();
        boolean stillExists = afterDeleteList.stream().anyMatch(m -> m.getId() == id);
        assertFalse(stillExists, "Mahasiswa harus sudah terhapus");
    }
}
