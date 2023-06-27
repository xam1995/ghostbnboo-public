package de.brightslearning.backend.ad;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdService {

    private AdDAO adDAO;

    @Autowired
    public AdService(AdDAO adDAO) {
        this.adDAO = adDAO;
    }

    public List<Ad> findAll(){
        return adDAO.findAll();
    }

    public Ad findById(Integer id){
        return adDAO.findById(id).orElse(null);
    }

    public Ad save(Ad ads){
        return adDAO.save(ads);
    }

    public Ad delete(Integer id){
        this.adDAO.deleteById(id);
        return this.adDAO.findById(id).orElse(null);
    }
}
