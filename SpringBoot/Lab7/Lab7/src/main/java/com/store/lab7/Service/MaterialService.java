package com.store.lab7.Service;

import com.store.lab7.Model.Materials;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class MaterialService {

    ArrayList<Materials> materials = new ArrayList<>();

    //get:

    public ArrayList<Materials> getAllMaterials() {
        return materials;
    }

    //add:
    public int addMaterials(Materials material) {
        if (material.getClosingDate() != null
                && material.getClosingDate().isBefore(material.getAvailableDate())) {
            return 1;
        }
        for (Materials m : materials) {
            if (m.getId().equals(material.getId())) {
                return 2;
            }
        }
        materials.add(material);
        return 0;
    }

    //update:
    public boolean updateMaterial(String id,Materials material){
        for(int i=0; i < materials.size(); i++){
           if(materials.get(i).getId().equalsIgnoreCase(id)){
               materials.set(i,material);
               return true;
           }
        }
        return false;
    }

    //delete:
    public boolean deleteMaterial(String id){
        for(Materials m: materials){
            if(m.getId().equalsIgnoreCase(id)){
                materials.remove(m);
                return true;
            }
        }
        return false;
    }

    //get
    public ArrayList<Materials> getMaterialsByCategory(String category) {
        ArrayList<Materials> result = new ArrayList<>();
        for (Materials m : materials) {
            if (m.getCategory().equalsIgnoreCase(category)) {
                result.add(m);
            }
        }
        if(! result.isEmpty())
            return result;
        else
            return null;
    }
    // extend exam:

    public int extendExam(String id, int days) {

        if (days <= 0) {
            return 1;
        }
        for (Materials m : materials) {
            if (m.getId().equals(id)) {
                //Cat != exam:
                if (!m.getCategory().equalsIgnoreCase("Exam")) {
                    return 2;
                }
                // no closing Date:
                if (m.getClosingDate() == null) {
                    return 3;
                }
                // closing date < today
                if (m.getClosingDate().isBefore(LocalDate.now())) {
                    return 4;
                }
                //extended
                m.setClosingDate(m.getClosingDate().plusDays(days));
                return 0;
            }
        }
        // not exist
        return 5;
    }

    public ArrayList<Materials> getAvailableMaterialsByCourse(String courseId) {

        ArrayList<Materials> result = new ArrayList<>();
        for (Materials m : materials) {
            if (m.getCourseId().equals(courseId)
                    && !m.getAvailableDate().isAfter(LocalDate.now())
                    && (m.getClosingDate() == null
                    || !m.getClosingDate().isBefore(LocalDate.now()))) {
                result.add(m);
            }
        }
        if( !result.isEmpty())
            return result;
        else
            return null;
    }

    public ArrayList<Materials> getUpcomingExams(String courseId) {

        ArrayList<Materials> result = new ArrayList<>();
        for (Materials m : materials) {
            if (m.getCourseId().equals(courseId)
                    && m.getCategory().equalsIgnoreCase("Exam")
                    && m.getAvailableDate().isAfter(LocalDate.now())) {

                result.add(m);
            }
        }
        if( !result.isEmpty())
            return result;
        else
            return null;
    }


}
