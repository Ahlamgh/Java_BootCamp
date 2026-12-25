package com.store.lab7.Service;

import com.store.lab7.Model.Course;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class CourseService {

    ArrayList<Course> courses = new ArrayList<>();
    //get:
    public ArrayList<Course> getAllCourses(){
        return courses;
    }
    //add:
    public int addCourse(Course course) {
        if (course.getEndDate().isBefore(course.getStartDate())) {
            return 1;
        }
        for (Course c : courses) {

            if (c.getId().equals(course.getId())) {
                return 2;
            }
        }
        courses.add(course);
        return 0;
    }

    //update:
    public boolean updateCourse(String id,Course course ){
        for(int i= 0; i< courses.size(); i++){
            if(courses.get(i).getId().equalsIgnoreCase(id)){
                courses.set(i,course);
                return true;
            }
        }
        return false;
    }

    //delete before check if any materlis has that id should remove it first then remove ID:
    public boolean deleteCourse(String id){
        for( Course c: courses){
            if(c.getId().equalsIgnoreCase(id)){
                courses.remove(c);
                return true;
            }
        }
        return false;
    }



    //get courses that are not started yet and has capacity > 0:

    public ArrayList<Course> getAvailableCourses() {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getCapacity() > 0 && c.getStartDate().isAfter(LocalDate.now())) {
                result.add(c);
            }
        }
        if(!result.isEmpty()) {
            return result;
        }else {
            return null;
        }
    }//end

    //change Assistant
    public int changeAssistant(String id, String assistantId) {
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                //Assistant cannot be the course teacher
                if (c.getTeacherId().equals(assistantId)) {
                    return 1;
                }
                //Course has already ended
               if (c.getEndDate().isBefore(LocalDate.now())) {
                    return 2;
                }
                //Assistant is assigned to another course during the same period
                for (Course other : courses) {

                    if (!other.getId().equals(id)
                            && other.getAssistantId().equals(assistantId)
                            && !other.getStartDate().isAfter(c.getEndDate())
                            && !other.getEndDate().isBefore(c.getStartDate())) {

                        return 3;
                    }
                }
                //Assistant changed successfully
                c.setAssistantId(assistantId);
                return 0;
            }
        }
        //Course not found
        return 4;
    }

    public ArrayList<Course> getCoursesByTeacher(String teacherId) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getTeacherId().equals(teacherId)) {
                result.add(c);
            }
        }
        if( !result.isEmpty())
            return result;
        else
            return null;
    }

    public String getCourseStatus(String id) {
        LocalDate today = LocalDate.now();
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                if (c.getStartDate().isAfter(today)) {
                    return "Upcoming";
                } else if (c.getEndDate().isBefore(today)) {
                    return "Completed";
                }else{
                    return "Active";
                }
            }
        }
        return null;
    }


}
