# Fetch strategy notes

The relationships stay lazy so loading one record does not automatically load its whole object graph. When an endpoint needs related data, load it in a repository query or map it to a DTO while the persistence context is open.

| Relationship | Mapping and owning side | Fetch | Cascade | Reason |
| --- | --- | --- | --- | --- |
| Agence to Vehicule | `Agence.vehicules` / `Vehicule.agence`; vehicle owns the foreign key | LAZY | None | A vehicle has its own lifecycle and should remain if an agency is removed. |
| Agence to Employe | `Agence.employes` / `Employe.agence`; employee owns the foreign key | LAZY | None | Employees are managed independently from an agency. |
| Vehicule to Equipement | Many-to-many; vehicle owns `vehicule_equipement` | LAZY | None | Equipment can be shared by several vehicles. |
| Client to Reservation | `Client.reservations` / `Reservation.client`; reservation owns the foreign key | LAZY | PERSIST | Saving a new client with its initial reservations can persist them together; later updates and deletes remain explicit. |
| Vehicule to Reservation | `Reservation.vehicule` owns the foreign key | LAZY | None | Reservations refer to vehicles without controlling their lifecycle. |
| Reservation to Contrat | `Reservation.contrat` / `Contrat.reservation`; contract owns the foreign key | LAZY | ALL from reservation | A contract belongs to its reservation and follows its lifecycle. |
| Vehicule to Maintenance | `Vehicule.maintenances` / `Maintenance.vehicule`; maintenance owns the foreign key | LAZY | PERSIST | New maintenance records can be persisted with a vehicle, while existing records are retained. |
| Contrat to Paiement | `Contrat.paiements` / `Paiement.contrat`; payment owns the foreign key | LAZY | ALL | Payments are part of the contract workflow and are managed with it. |

`EAGER` is useful only when related data is always needed. Here it would make ordinary reads heavier, so `LAZY` is the default. Access lazy data inside a transaction, or fetch only the required fields with a query or DTO. The in-memory database users are classroom examples; use a proper user store and external credentials for a deployed application.
