import java.util.List;

public interface  CandidateEmployeeService {
    public List<String> insertCandidateEmployee(String name,Integer age);
    public List<String> getListCandidateEmployee();
    public String updateCandidateEmployee(Integer id_candidate,String newName,Integer newAge);
}
