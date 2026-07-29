package br.com.dio.dao;

import br.com.dio.exepition.EmptyStorageExeption;
import br.com.dio.exepition.UserNotFoundException;
import br.com.dio.model.UserModel;


import java.util.ArrayList;
import java.util.List;

public class userDao {

    private long nextId = 1L;

    private final List<UserModel> models = new ArrayList<UserModel>();

        public UserModel save(final UserModel model) {
            model.setId(nextId++);
            models.add(model);
            return model;
        }

        public UserModel update(final UserModel model) {
                var toUpdate = findById(model.getId());
                models.remove(toUpdate);
                models.add(model);
                return model;
        }

        public void delete (final long id) {
            var todelete = findById(id);
            models.remove(todelete);
        }

public UserModel findById(final long id) {

            verifyStorage();
   var message = String.format("Nao existe comk o id %s cadastro", id);
            return models.stream().filter(u -> u.getId() == id)
            .findFirst().orElseThrow(() -> new UserNotFoundException(message));

}

    public List<UserModel> findAll() {
            List <UserModel> result = null;
            try {
                verifyStorage();
                result = models;
            }catch(EmptyStorageExeption ex){
                ex.printStackTrace();
                result = new  ArrayList<>();
            }



            return result;
    }

    private void verifyStorage(){
            if (models.isEmpty()) throw new EmptyStorageExeption("O armazem esta fazio");

    }
}