package br.ifsp.contacts_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.ifsp.contacts_api.model.Contact;
import java.util.List; // Não esqueça de importar a classe List!

/**
 * Esta interface extende JpaRepository, que nos fornece métodos prontos 
 * para acessar e manipular dados no banco de dados. Basta especificar 
 * a classe de entidade (Contact) e o tipo da chave primária (Long).
 */
public interface ContactRepository extends JpaRepository<Contact, Long> {
    
    /**
     * Busca contatos pelo nome exato.
     * O Spring Data JPA implementa este método automaticamente.
     * @param name O nome a ser buscado.
     * @return Uma lista de contatos com o nome fornecido.
     */
    List<Contact> findByName(String name);

}