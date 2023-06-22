package de.brightslearning.backend.ad;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdService {

    ArrayList<Ad> ads = new ArrayList<>();

    @PostConstruct
    private void generateData(){
        this.ads.add(new Ad(44, "jkhsd", "aiolhfs", "kjhsdf", 55));
        this.ads.add(new Ad(45, "asd", "fdgdfg", "kjhsdf", 55));
        this.ads.add(new Ad(46, "jkggsgdfhsd", "xxxxxxxxxxxx", "kjhsdf", 55));
    }

    public List<Ad> findAll(){
        return this.ads;
    }

    public Ad findyById(Integer id){
        for(Ad ad: this.ads){
            if(ad.getId().equals(id)){
                return ad;
            }
        }
        return null;
    }

    public Ad save(Ad ads){
        this.ads.add(ads);
        return ads;
    }

    public Ad delete(Integer id){

        for(Ad ad: ads){
            if(ad.getId().equals(id)){
                this.ads.remove(ad);
                return ad;
            }
        }
        return null;
    }

}
