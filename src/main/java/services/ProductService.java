package services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repositories.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public void addOneProduct() {
        //throw new RuntimeException(":(");

        //when i throw and treat an exception
        // is a transactional going to be rolled when?
        try {
            productRepository.addProduct("Juice");

            throw new RuntimeException(":(");
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

}
