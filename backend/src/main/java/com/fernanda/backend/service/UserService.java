package com.fernanda.backend.service;

// importa nossa entidade User
import com.fernanda.backend.entity.User;

// importa camada Repository
import com.fernanda.backend.repository.UserRepository;

// annotation que diz ao Spring:
// "essa classe é um componente de negócio"
import org.springframework.stereotype.Service;

// importa List (coleção de objetos)
import java.util.List;

// registra essa classe como bean Spring
@Service
public class UserService {

    /*
      final =
      depois de inicializado, nunca muda

      boa prática para dependências
    */
    private final UserRepository repository;


    /*
      CONSTRUCTOR INJECTION

      Spring vê esse construtor
      cria UserRepository automaticamente
      injeta aqui dentro

      isso chama Injeção de Dependência (Dependency Injection)
    */
    public UserService(UserRepository repository) {
        this.repository = repository;
    }


    /*
      método de negócio:

      recebe um usuário
      salva no banco
      devolve usuário salvo
    */
    public User save(User user) {
        return repository.save(user);
    }


    /*
      busca todos usuários no banco
    */
    public List<User> findAll() {
        return repository.findAll();
    }
}