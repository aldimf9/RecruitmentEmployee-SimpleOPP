
import java.util.ArrayList;
import java.util.List;

public class Certification extends GeneralExperience  {  

    @Override
    public List<String> insertExperience(String experienceName) {
        List<String> data = new ArrayList<>();
        data.add(String.format("{\"id\":1,\"Name Experience\":%s\"}", experienceName));
        return data ;
    }

    @Override
    public List<String> getListExperience() {
        List<String> data = new ArrayList<>();
        data.add("{\"id\":1,\"Name Experience\":\"Basic Problem Solving\"\"}");
        return data ;
    }

    @Override
    public String updateExperience(Integer id_experience, String newExperienceName) {
        return "Success";
    }

    @Override
    public String deleteExperience(Integer id_experience) {
        return "Success";
    }
}
