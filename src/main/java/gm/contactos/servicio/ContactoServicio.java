package gm.contactos.servicio;

import gm.contactos.modelo.Contacto;
import gm.contactos.repositorio.ContactoReposiotio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactoServicio implements IContactoServicio {
    @Autowired
    private ContactoReposiotio contactoReposiotio;

    @Override
    public List<Contacto> listarContactos() {
        return contactoReposiotio.findAll();
    }

    @Override
    public Contacto buscarContactoPorId(Integer idContacto) {
        Contacto contacto = contactoReposiotio.findById(idContacto).orElse(null);
        return contacto;
    }

    @Override
    public void guardarContacto(Contacto contacto) {
        contactoReposiotio.save(contacto);
    }

    @Override
    public void eliminarContacto(Contacto contacto) {
        contactoReposiotio.delete(contacto);
    }
}
