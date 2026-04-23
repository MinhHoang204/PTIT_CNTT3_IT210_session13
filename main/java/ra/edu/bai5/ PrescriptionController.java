@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {
    @Autowired
    private PrescriptionService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "prescription/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "prescription/create";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Prescription p, Model model) {
        try {
            service.save(p);
            return "redirect:/prescriptions";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "prescription/create";
        }
    }

    @GetMapping("/search")
    public String search(@RequestParam String code, Model model) {
        model.addAttribute("list", service.search(code));
        return "prescription/list";
    }
}