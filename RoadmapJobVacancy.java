
import java.util.ArrayList;
import java.util.List;

public class RoadmapJobVacancy implements RoadmapJobVacancyService{ 

    @Override
    public List<String> insertRoadmap(Integer id_job,Integer id_candidate,String phase) {
        List<String> data = new ArrayList<>();
        data.add(String.format("{\"id\":1,\"id_job\":%d,\"id_candidate\":%d,\"phase\":\"%s\"}", id_job, id_candidate,phase));
        return data ;
    }
}
