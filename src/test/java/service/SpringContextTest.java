package service;

import model.ModelMahasiswa;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SpringContextTest {

    @Test
    public void testSpringContextAndServiceCRUD() {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        MahasiswaService service = (MahasiswaService) context.getBean("mahasiswaService");
        assertNotNull(service, "MahasiswaService bean harus tersedia di Spring Context");

        ModelMahasiswa mhs = new ModelMahasiswa("50423376", "Diaz Spring Test", "3IA01");
        service.simpan(mhs);
        assertTrue(mhs.getId() > 0, "ID harus terisi setelah disimpan");

        int id = mhs.getId();
        List<ModelMahasiswa> list = service.getAll();
        assertTrue(list.stream().anyMatch(m -> m.getId() == id), "Data harus ditemukan via Spring Service");

        service.hapus(id);
        List<ModelMahasiswa> afterDelete = service.getAll();
        assertFalse(afterDelete.stream().anyMatch(m -> m.getId() == id), "Data harus terhapus via Spring Service");
    }
}
