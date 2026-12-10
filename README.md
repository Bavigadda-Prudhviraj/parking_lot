# 🅿️ Parking Lot — LLD Machine Coding

A low-level-design implementation of a **multi-floor parking lot** in Java. It issues tickets at entry gates and assigns parking spots through **pluggable assignment strategies**, chosen with a factory.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![LLD](https://img.shields.io/badge/Low%20Level%20Design-1a1a1f?style=flat-square)

## Features

- Multiple **floors, spots, entry/exit gates and operators**
- **Issue ticket** at an entry gate: finds the gate and its operator, registers the vehicle if it's new, and assigns a spot
- **Billing and payments** modelled with status enums
- **11 spot-assignment strategies**, chosen at runtime:

| Strategy | Idea |
|---|---|
| `FirstAvailableSpotStrategy` | First free spot found |
| `NearestToEntryGateStrategy` | Closest to the gate the vehicle entered |
| `LowestFloorFirstStrategy` | Fill lower floors first |
| `MostAvailableSpotsStrategy` / `LeastAvailableSpotsStrategy` | Balance or pack floors |
| `VehicleTypeBasedStrategy` | Match spot type to vehicle type |
| `ZoneBasedStrategy` | Keep vehicles in their zone |
| `ReservedSpotsStrategy` | Honour reserved spots |
| `TimeBasedStrategy` | Depends on time of day |
| `RandomizedStrategy` | Spread load randomly |

## Design

```mermaid
classDiagram
    ParkingLot "1" --> "*" ParkingFloor
    ParkingLot "1" --> "*" Gate
    ParkingFloor "1" --> "*" ParkingSpot
    Gate --> Operator
    Ticket --> Vehicle
    Ticket --> Gate
    Ticket --> ParkingSpot
    Bill --> Ticket
    Bill "1" --> "*" Payment
    class ParkingSpotAssignmentStrategy {
        <<interface>>
        assignParkingSpot(vehicle, lot)
    }
    ParkingSpotAssignmentStrategyFactory ..> ParkingSpotAssignmentStrategy : creates
    TicketService --> ParkingSpotAssignmentStrategy
```

| Pattern | Where |
|---|---|
| **Strategy** | `ParkingSpotAssignmentStrategy` and its 11 implementations |
| **Factory** | `ParkingSpotAssignmentStrategyFactory` picks a strategy from `ParkingSpotStrategyType` |
| **Layered architecture** | `TicketController` → `TicketService` → repositories, with request/response DTOs |

## Run it

```bash
git clone https://github.com/Bavigadda-Prudhviraj/parking_lot.git
cd parking_lot
./mvnw spring-boot:run
```

---

Built by **[Bavigadda Prudhviraj](https://github.com/Bavigadda-Prudhviraj)** · [Portfolio](https://bavigadda-prudhviraj.netlify.app) · More LLD: [Splitwise](https://github.com/Bavigadda-Prudhviraj/split_wise) · [BookMyShow](https://github.com/Bavigadda-Prudhviraj/BookMyShow)
