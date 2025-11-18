CLOUD VENDOR API - README
=========================

Project Overview
----------------
Cloud Vendor API is a Spring Boot application that exposes REST APIs 
to manage Cloud Vendor details. The project also includes Swagger UI 
(Swagger 2 – Springfox) for API documentation and Postman support 
for testing endpoints.

Technologies Used
-----------------
- Java (JDK 8/11/17)
- Spring Boot (Web, JPA if needed)
- Swagger 2 (Springfox)
- Postman for testing
- MySQL (optional, if connected)
- Maven as build tool

Project Package Structure
-------------------------
com.example.demoapp
│
├── controller
├── service
├── repository
├── model/entity
└── DemoappApplication.java

-----------------------------------------------------------
SWAGGER CONFIGURATION (from DemoappApplication.java)
-----------------------------------------------------------

@Bean
public Docket swaggerConfiguration() {
    return new Docket(DocumentationType.SWAGGER_2)
            .select()
            .apis(RequestHandlerSelectors.basePackage("com.example.demoapp"))
            .paths(PathSelectors.any())
            .build()
            .apiInfo(apiInfo());
}

private ApiInfo apiInfo() {
    return new ApiInfo(
            "Cloud Vendor API",
            "API documentation for Cloud Vendor application",
            "1.0",
            "Free to use",
            new Contact("Your Name", "http://example.com", "you@example.com"),
            "API License",
            "http://example.com",
            Collections.emptyList()
    );
}

-----------------------------------------------------------
SWAGGER URLS (Springfox)
-----------------------------------------------------------
- Swagger UI:
  http://localhost:8080/swagger-ui.html

- Swagger API Docs (JSON):
  http://localhost:8080/v2/api-docs

If Swagger returns 404:
- Ensure Spring Boot version is 2.x
- Ensure springfox-swagger2 and springfox-swagger-ui dependencies exist

-----------------------------------------------------------
POSTMAN USAGE
-----------------------------------------------------------
Use the following endpoints in Postman:

1. GET all cloud vendors
   GET http://localhost:8080/cloudvender

2. GET vendor by ID
   GET http://localhost:8080/cloudvender/{id}

3. POST - Create new cloud vendor
   POST http://localhost:8080/cloudvender
   Body (JSON):
   {
     "vendorName": "Amazon AWS",
     "vendorCode": "AWS100",
     "vendorAddress": "USA",
     "vendorPhone": "1234567890"
   }

4. PUT - Update cloud vendor
   PUT http://localhost:8080/cloudvender/{id}
   Body (JSON):
   {
     "vendorName": "AWS Updated",
     "vendorCode": "AWS200",
     "vendorAddress": "Updated Address",
     "vendorPhone": "9876543210"
   }

5. DELETE vendor
   DELETE http://localhost:8080/cloudvender/{id}

-----------------------------------------------------------
SAMPLE CONTROLLER CODE
-----------------------------------------------------------

@RestController
@RequestMapping("/cloudvender")
@CrossOrigin
public class CloudVenderController {

    private final CloudVenderService cloudVenderService;

    public CloudVenderController(CloudVenderService cloudVenderService) {
        this.cloudVenderService = cloudVenderService;
    }

    @GetMapping
    public List<CloudVender> getAllVenders() {
        return cloudVenderService.getAllVenders();
    }

    @GetMapping("/{id}")
    public CloudVender getVenderById(@PathVariable String id) {
        return cloudVenderService.getVender(id);
    }

    @PostMapping
    public String createVender(@RequestBody CloudVender vendor) {
        cloudVenderService.createVender(vendor);
        return "Vendor created successfully";
    }

    @PutMapping("/{id}")
    public String updateVender(@PathVariable String id, @RequestBody CloudVender vendor) {
        cloudVenderService.updateVender(id, vendor);
        return "Vendor updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteVender(@PathVariable String id) {
        cloudVenderService.deleteVender(id);
        return "Vendor deleted successfully";
    }
}

-----------------------------------------------------------
HOW TO RUN THE PROJECT
-----------------------------------------------------------
1. Build the project:
   mvn clean package

2. Run with Spring Boot:
   mvn spring-boot:run

3. OR run the generated JAR:
   java -jar target/demoapp-0.0.1-SNAPSHOT.jar

Default port: 8080

-----------------------------------------------------------
PUT vs POST Quick Notes
-----------------------------------------------------------
POST:
- Create a new resource
- Not idempotent
- Example endpoint: POST /cloudvender

PUT:
- Update existing resource
- Idempotent
- Example endpoint: PUT /cloudvender/{id}

-----------------------------------------------------------
TROUBLESHOOTING
-----------------------------------------------------------
- Swagger UI not loading:
  ✔ Ensure using Spring Boot 2.x (Springfox breaks in Boot 3.x)
  ✔ Add required Springfox dependencies
  ✔ Check CORS only if accessing from outside localhost

- Postman 404:
  ✔ Check endpoint mapping @RequestMapping("/cloudvender")
  ✔ Use correct HTTP method (GET/POST/PUT/DELETE)

-----------------------------------------------------------
END OF README
-----------------------------------------------------------
