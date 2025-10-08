
import java.util.ArrayList;
import java.util.List;

public class CandidateEmployee implements CandidateEmployeeService {

    @Override
    public List<String> insertCandidateEmployee(String name, Integer age) {
        List<String> data = new ArrayList<>();
        data.add(String.format("{\"id\":1,\"name\":%s,\"age\":%d\"}", name,age));
        return data ;
    }

    @Override
    public List<String> getListCandidateEmployee() {
        List<String> data = new ArrayList<>();
        data.add("{\"id\":1,\"name\":\"Joko\",\"age\":24\"}");
        return data ;
    }

    @Override
    public String updateCandidateEmployee(Integer id_candidate, String newName, Integer newAge) {
        return "Success";
    }
}
