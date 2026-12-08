Class: Reservation
Responsibilities: Hold requester, facility, and hours (encapsulated); validate hours; compute its own total cost
Collaborators: Requester, Facility, PricingPolicy

Class: Facility (abstract)
Responsibilities: Know its name; provide its hourly rate
Collaborators: Reservation

Class: Classroom
Responsibilities: Provide hourly rate of $50
Collaborators: Facility (superclass), PricingPolicy

Class: ConferenceRoom
Responsibilities: Provide hourly rate of $100
Collaborators: Facility (superclass), PricingPolicy

Class: Auditorium
Responsibilities: Provide hourly rate of $250
Collaborators: Facility (superclass), PricingPolicy

Class: Requester (abstract)
Responsibilities: Know name and email; provide its discount rate
Collaborators: Reservation

Class: Student
Responsibilities: Provide discount of 50%
Collaborators: Requester (superclass), PricingPolicy

Class: Faculty
Responsibilities: Provide discount of 25%
Collaborators: Requester (superclass), PricingPolicy

Class: GeneralRequester
Responsibilities: Provides no discount 
Collaborators: Requester (superclass), PricingPolicy

Class: PricingPolicy
Responsibilities: Calculate total = facility rate × hours × (1 − requester discount)
Collaborators: Facility, Requester

Class: ReservationRepository (interface)
Responsibilities: Save and retrieve reservation records
Collaborators: Reservation

Class: FileReservationRepository
Responsibilities: Append each reservation record (requester name, facility name, hours, total) to reservations.txt; handle file write failures
Collaborators: ReservationRepository (interface), Reservation

Class: NotificationService (interface)
Responsibilities: Send confirmation to the requester; display confirmation details
Collaborators: Reservation, Requester

Class: ConsoleNotificationService
Responsibilities: Print the confirmation details (requester, facility, hours, total); report that a confirmation is being sent to the requester's email; print the processing timestamp
Collaborators: NotificationService (interface), Reservation, Requester

Class: ReservationService
Responsibilities: Coordinate the workflow: create reservation, price it, save it, notify the requester
Collaborators: Reservation, PricingPolicy, ReservationRepository, NotificationService