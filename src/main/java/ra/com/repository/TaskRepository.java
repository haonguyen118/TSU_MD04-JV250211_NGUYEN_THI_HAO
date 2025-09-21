package ra.com.repository;

import org.springframework.stereotype.Repository;
import ra.com.model.Task;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class TaskRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public List<Task> findAll(int page, int size, String search) {
        int offset = (page > 0)?(page-1)*size:0;
        if(search != null && !search.isEmpty()){
            return entityManager.createQuery("from Task where task_name like :search", Task.class)
                    .setParameter("search","%"+ search+"%")
                    .setFirstResult(offset)
                    .setMaxResults(size)
                    .getResultList();
        }else {
            return entityManager.createQuery("from Task", Task.class)
                    .setFirstResult(offset)
                    .setMaxResults(size)
                    .getResultList();
        }

    }
    public Long count(String search) {
        if(search != null && !search.isEmpty()){
            return entityManager.createQuery("select count (id) from Task where task_name like :search", Long.class)
                    .setParameter("search", "%"+search+"%")
                    .getSingleResult();
        }else {
            return entityManager.createQuery("select count(id) from Task",Long.class)
                    .getSingleResult();
        }
    }

    public boolean save(Task task) {
        try{
            entityManager.persist(task);
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    public Task findById(int id) {
        return entityManager.createQuery("from Task where id=:id", Task.class)
                .setParameter("id", id)
                .getSingleResult();
    }
    public boolean checkExistTaskName(String task_name) {
        return entityManager.createQuery("select count(t) from Task t where task_name = :task_name",Long.class)
                .setParameter("task_name", task_name)
                .getSingleResult()>0;
    }

    public boolean checkExistTaskNameUpdate(String task_name, int task_id) {
        return entityManager.createQuery("select count(t) from Task t where task_name = :task_name and task_id != :task_id", Long.class)
                .setParameter("task_name", task_name)
                .setParameter("task_id", task_id)
                .getSingleResult()>0;
    }

    public boolean updateTask(Task task) {
        try{
            entityManager.merge(task);
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteById(int task_id) {
        try{
            entityManager.remove(findById(task_id));
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }

}
