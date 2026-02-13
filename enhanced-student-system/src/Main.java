import controller.StudentController;
import db.StudentDb;
import mapper.StudentMapper;
import model.dao.StudentDao;
import model.dao.StudentDaoImpl;
import model.service.StudentService;
import model.service.StudentServiceImp;
import view.StudentView;

public class Main {
    public static void main(String[] args) {

        StudentView view = new StudentView();
        StudentDb db = new StudentDb();
        StudentDao dao = new StudentDaoImpl(db);
        StudentMapper mapper = new StudentMapper();
        StudentService service = new StudentServiceImp(dao, mapper);
        StudentController controller = new StudentController(view, service);

        controller.run();
    }
}
