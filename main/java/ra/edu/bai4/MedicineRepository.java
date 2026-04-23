@Repository
public class MedicineRepository {
    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findExpiredMedicines(Date currentDate) {
        Session session = sessionFactory.getCurrentSession();
        String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";
        return session.createQuery(hql, Medicine.class)
                .setParameter("currentDate", currentDate)
                .getResultList();
    }
}