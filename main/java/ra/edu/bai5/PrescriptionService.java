@Service
@Transactional
public class PrescriptionService {
    @Autowired
    private PrescriptionRepository repo;

    public List<Prescription> getAll() {
        return repo.findAll();
    }

    public void save(Prescription p) {
        p.getDetails().forEach(d -> {
            if (d.getQuantity() < 0) {
                throw new RuntimeException("Số lượng không được âm");
            }
        });

        repo.save(p);
    }

    public List<Prescription> search(String code) {
        return repo.findByPatientCode(code);
    }
}