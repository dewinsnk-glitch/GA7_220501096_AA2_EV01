package co.sena.app;

import co.sena.dao.ClienteDAO;
import co.sena.model.Cliente;
import java.util.List;

public class App {
    public static void main(String[] args) {
        ClienteDAO dao = new ClienteDAO();

        try {
            // Insertar nuevo cliente
            Cliente nuevo = new Cliente(null, "Maria Lopez", "maria@example.com", "3120001111", "Calle 20 #30-10");
            int idGenerado = dao.insert(nuevo);
            System.out.println("Cliente insertado con ID: " + idGenerado);

            // Consultar lista de clientes (nota: método correcto listAll)
            List<Cliente> lista = dao.listAll();
            lista.forEach(System.out::println);

            // Actualizar cliente
            Cliente editar = lista.get(0);
            editar.setTelefono("3109999999");
            dao.update(editar);
            System.out.println("Cliente actualizado.");

            // Eliminar cliente
            dao.delete(idGenerado);
            System.out.println("Cliente eliminado.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
