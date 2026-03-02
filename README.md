# gaurav - booking -platform-(GV) - Java 8

This is a **minimal** Spring Boot project designed for interview submission.
It focuses only on the required scenarios (no UI).

## Covered Use Cases
### Read Scenario
Browse shows by city + movie + date:
GET http://localhost:8080/api/v1/browse/shows?city=Bangalore&movieName=Interstellar&date=2026-03-05

Resonse --
{
    "city": "Bangalore",
    "movieName": "Interstellar",
    "date": "2026-03-05",
    "shows": [
        {
            "showId": "sh1",
            "startTime": "2026-03-05T09:30:00Z",
            "basePrice": 250
        }
    ]
}

### Offers
- 50% discount on 3rd ticket
- 20% discount on afternoon show
Offer is applied during booking amount calculation (simple if/else).

### Write Scenario
Book tickets with seat selection + seat locking:
POST http://localhost:8080/api/v1/bookings

Body -

{
  "userId": "U1",
  "showId": "sh1",
  "seatNumbers": ["A1", "A2", "A3"]
}

Response -

{
    "bookingId": "b-815b2167-eaac-498d-a63a-2504a8a4004d",
    "status": "PENDING",
    "amount": 625,
    "createdAt": "2026-03-02T16:49:47.145Z",
    "seats": [
        "A1",
        "A2",
        "A3"
    ],
    "offerApplied": "THIRD_TICKET_50_PERCENT"
}
	
}

Confirm booking:
POST http://localhost:8080/api/v1/bookings/b-815b2167-eaac-498d-a63a-2504a8a4004d/confirm


Body- ["A1", "A2", "A3"]

Response - 

{
    "bookingId": "b-815b2167-eaac-498d-a63a-2504a8a4004d",
    "status": "CONFIRMED",
    "amount": 625,
    "createdAt": "2026-03-02T16:49:47.145Z",
    "seats": [
        "A1",
        "A2",
        "A3"
    ]
}

## Run
```bash
mvn spring-boot:run
```

H2 Console: http://localhost:8080/h2  
JDBC URL: `jdbc:h2:mem:bookingdb`
