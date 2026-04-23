@Repository
@Transactional
public class PrescriptionRepository {
    @Autowired
    private SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        Session session = sessionFactory.getCurrentSession();
        String hql = "SELECT p FROM Prescription p LEFT JOIN FETCH p.details";
        return session.createQuery(hql, Prescription.class).getResultList();
    }

    public void save(Prescription prescription) {
        sessionFactory.getCurrentSession().saveOrUpdate(prescription);
    }

    public List<Prescription> findByPatientCode(String code) {
        String hql = "FROM Prescription p WHERE p.patientCode = :co
        return sessionFactory.getCurrentSession()
                .createQuery(hql, Prescription.class)
                .setParameter("code", code)
                .getResultList();
    }
}