package it.ICasiDUso.mechanical;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.util.Pair;

import it.ICasiDUso.mechanical.entity.CarEntity;
import it.ICasiDUso.mechanical.entity.OwnerEntity;
import it.ICasiDUso.mechanical.entity.PieceEntity;
import it.ICasiDUso.mechanical.utils.Enums;
import jakarta.transaction.Transactional;
import it.ICasiDUso.mechanical.entity.VehicleEntity;
import it.ICasiDUso.mechanical.facade.Facade;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootTest(properties = "spring.profiles.active=test")
class MechanicalApplicationTests {

	@Autowired
	private Facade facade;

	@Test
	void contextLoads() {
	}

	// ---- BASIC TESTS ----

	@Test
	// to avoid lazy search in oneToMany relations
	@Transactional
	void createCar() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");

		assertEquals("AB123CD", facade.readVehicle("AB123CD").getLicensePlate());
		assertEquals("3280465826", facade.readOwner("3280465826").getPhoneNumber());
		assertEquals("3280465826", facade.readVehicle("AB123CD").getOwner().getPhoneNumber());
		assertEquals("AB123CD", facade.readOwner("3280465826").getVehicles().get(0).getLicensePlate());
	}

	@Test
	// to avoid lazy search in oneToMany relations
	@Transactional
	void createMotorcycle() {
		facade.createMotorcycle("CD7182", "Bmw", "R1300GS", 600,
				2024, 5000, 8000f, Enums.VehiclePowerSupply.DIESEL, true, true,
				Enums.MotorcycleNeededLicence.A1, Enums.MotorcycleType.SPORT, "3280465826", "Luca", "Rossi");

		assertEquals("CD7182", facade.readVehicle("CD7182").getLicensePlate());
		assertEquals("3280465826", facade.readOwner("3280465826").getPhoneNumber());
		assertEquals("3280465826", facade.readVehicle("CD7182").getOwner().getPhoneNumber());
		assertEquals("CD7182", facade.readOwner("3280465826").getVehicles().get(0).getLicensePlate());
	}

	@Test
	@Transactional
	void createReadPiece() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");

		facade.createPiece(345, "Carburatore", 200.5f, 1);

		facade.associatePieceToVehicle("AB123CD", 345);

		PieceEntity piece = facade.readPiece(345);

		assertEquals(200.5f, piece.getPrice());
		assertEquals("AB123CD", piece.getVehicles().get(0).getLicensePlate());
	}

	@Test
	@Transactional
	void readVehicle() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");

		VehicleEntity vehicle = facade.readVehicle("AB123CD");
		assertEquals("AB123CD", vehicle.getLicensePlate());
		assertEquals("Fiat", vehicle.getModel());
		assertEquals("Panda", vehicle.getBrand());
		assertEquals("3280465826", vehicle.getOwner().getPhoneNumber());
	}

	@Test
	@Transactional
	void readOwner() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");

		OwnerEntity owner = facade.readOwner("3280465826");
		assertEquals("3280465826", owner.getPhoneNumber());
		assertEquals("Luca", owner.getName());
		assertEquals("Rossi", owner.getSurname());
		assertEquals(owner.getVehicles().get(0).getLicensePlate(), "AB123CD");
	}

	@Test
	@Transactional
	void readPiece() {
		createReadPiece();
	}

	@Test
	@Transactional
	void updateCar() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");

		facade.updateCar("AB123CD", "Fiat", "Panda", 2000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN);

		assertEquals(2000, facade.readVehicle("AB123CD").getEngineCapacity());
		assertEquals("3280465826", facade.readVehicle("AB123CD").getOwner().getPhoneNumber());
		assertThrows(RuntimeException.class, () -> {
			facade.updateCar("GA835PE", "Fiat", "Panda", 2000,
					2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
					Enums.CarType.SEDAN);
		});
	}

	@Test
	@Transactional
	void updateMotorcycle() {
		facade.createMotorcycle("CD7182", "Bmw", "R1300GS", 600,
				2024, 5000, 8000f, Enums.VehiclePowerSupply.DIESEL, true, true,
				Enums.MotorcycleNeededLicence.A1, Enums.MotorcycleType.SPORT, "3280465826", "Luca", "Rossi");

		facade.updateMotorcycle("CD7182", "Bmw", "R1300GS", 600, 2024, 8000, 8000f,
				Enums.VehiclePowerSupply.DIESEL, true, true, Enums.MotorcycleNeededLicence.A1,
				Enums.MotorcycleType.SPORT);

		assertEquals(8000, facade.readVehicle("CD7182").getKilometers());
		assertEquals("3280465826", facade.readVehicle("CD7182").getOwner().getPhoneNumber());
		assertThrows(RuntimeException.class, () -> {
			facade.updateMotorcycle("FP3795", "Bmw", "R1300GS", 600, 2024, 8000, 8000f,
					Enums.VehiclePowerSupply.DIESEL, true, true, Enums.MotorcycleNeededLicence.A1,
					Enums.MotorcycleType.SPORT);
		});
	}

	@Test
	@Transactional
	void updateOwner() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");

		facade.updateOwner("3280465826", "Mario", "Rossi");

		assertEquals("AB123CD", facade.readOwner("3280465826").getVehicles().get(0).getLicensePlate());

		assertThrows(RuntimeException.class, () -> {
			facade.updateOwner("5782846018", "Mario", "Rossi");
		});
	}

	@Test
	@Transactional
	void updatePiece() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");

		facade.createPiece(347, "Carburatore", 231.5f, 2);

		facade.updatePiece(347, "Carburatore", 275.8f, 1);

		assertEquals(275.8f, facade.readPiece(347).getPrice());
		assertEquals(1, facade.readPiece(347).getInStock());
		assertThrows(RuntimeException.class, () -> {
			facade.updatePiece(186, "Carburatore", 275.8f, 2);
		});
	}

	@Test
	@Transactional
	void deletePiece() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");

		facade.createPiece(347, "Carburatore", 231.5f, 2);
		facade.createPiece(586, "Biella", 36.8f, 1);

		facade.associatePieceToVehicle("AB123CD", 586);
		facade.associatePieceToVehicle("AB123CD", 347);

		facade.deletePiece(347);
		facade.deletePiece(586);

		assertEquals(0, facade.readVehicle("AB123CD").getPieces().size());
	}

	@Test
	@Transactional
	void deleteVehicle() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");

		facade.createPiece(347, "Carburatore", 231.5f, 2);
		facade.createPiece(586, "Biella", 36.8f, 1);

		facade.associatePieceToVehicle("AB123CD", 586);
		facade.associatePieceToVehicle("AB123CD", 347);

		facade.deleteVehicle("AB123CD");

		assertEquals(null, facade.readVehicle("AB123CD"));
		assertEquals(null, facade.readOwner("3280465826"));
		assertEquals(0, facade.readPiece(347).getVehicles().size());
		assertEquals(0, facade.readPiece(586).getVehicles().size());
	}


	// ---- MORE TESTS ----

	@Test
	@Transactional
	void noOwnerVehicle() {
		CarEntity car = new CarEntity(
				"AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f,
				Enums.VehiclePowerSupply.DIESEL,
				(byte) 5, (byte) 4,
				Enums.CarType.SEDAN);

		assertThrows(RuntimeException.class, () -> {
			facade.getVehicleService().save(car);
		});
	}

	@Test
	// to avoid lazy search in oneToMany relations
	@Transactional
	void createTwoVehiclesSameOwner() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");
		facade.createMotorcycle("CD7182", "Bmw", "R1300GS", 600,
				2024, 5000, 8000f, Enums.VehiclePowerSupply.DIESEL, true, true,
				Enums.MotorcycleNeededLicence.A1, Enums.MotorcycleType.SPORT, "3280465826", "Luca", "Rossi");

		OwnerEntity owner = facade.readOwner("3280465826");
		List<VehicleEntity> vehicles = owner.getVehicles();

		assertEquals(2, vehicles.size());
		assertEquals("AB123CD", vehicles.get(0).getLicensePlate());
		assertEquals("CD7182", vehicles.get(1).getLicensePlate());
	}

	@Test
	// to avoid lazy search in oneToMany relations
	@Transactional
	void duplicatedElements() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");
		facade.createMotorcycle("CD7182", "Bmw", "R1300GS", 600,
				2024, 5000, 8000f, Enums.VehiclePowerSupply.DIESEL, true, true,
				Enums.MotorcycleNeededLicence.A1, Enums.MotorcycleType.SPORT, "3280465826", "Luca", "Rossi");

		assertThrows(RuntimeException.class, () -> {
			facade.createCar("AB123CD", "Fiat", "Panda", 1000,
					2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
					Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");
		});
		assertThrows(RuntimeException.class, () -> {
			facade.createMotorcycle("CD7182", "Bmw", "R1300GS", 600,
					2024, 5000, 8000f, Enums.VehiclePowerSupply.DIESEL, true, true,
					Enums.MotorcycleNeededLicence.A1, Enums.MotorcycleType.SPORT, "3280465826", "Luca", "Rossi");
		});

		facade.createPiece(347, "Carburatore", 231.5f, 2);

		assertThrows(RuntimeException.class, () -> {
			facade.createPiece(347, "Carburatore", 231.5f, 2);
		});
		
		facade.associatePieceToVehicle("AB123CD", 347);

		OwnerEntity owner = facade.readOwner("3280465826");
		List<VehicleEntity> vehicles = owner.getVehicles();

		assertEquals(1, facade.getPieceService().findAll().size());
		assertEquals(2, vehicles.size());
		assertEquals("AB123CD", vehicles.get(0).getLicensePlate());
		assertEquals("CD7182", vehicles.get(1).getLicensePlate());
		assertEquals(347, vehicles.get(0).getPieces().get(0).getId());

		assertThrows(RuntimeException.class, () -> {
			facade.createCar("AB123CD", "Fiat", "Panda", 1000,
					2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
					Enums.CarType.SEDAN, "9361056284", "Marco", "Verdi");
		});
	}

	@Test
	@Transactional
	// to avoid lazy search in oneToMany relations
	void associateUnexistingPiece() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");

		facade.createPiece(981, "Carburatore", 231.5f, 2);

		assertThrows(RuntimeException.class, () -> {
			facade.associatePieceToVehicle("AB123CD", 723);
		});
	}

	@Test
	@Transactional
	void associatePieceToPiece() {
		facade.createPiece(1, "Cilindro", 1000f, 2);
		facade.createPiece(2, "Pistone1", 200f, 2);
		facade.createPiece(3, "Pistone2", 200f, 2);
		facade.createPiece(4, "Pistone3", 200f, 2);
		
		facade.associatePieceToPiece(facade.readPiece(1).getId(),facade.readPiece(2).getId());
		facade.associatePieceToPiece(facade.readPiece(1).getId(),facade.readPiece(3).getId());
		facade.associatePieceToPiece(facade.readPiece(1).getId(),facade.readPiece(4).getId());

		assertEquals(3, facade.readPiece(1).getPairedPieces().size());
		assertEquals(1, facade.readPiece(2).getPairedPieces().size());
		assertEquals(1, facade.readPiece(3).getPairedPieces().size());
		assertEquals(1, facade.readPiece(4).getPairedPieces().size());

		facade.deletePiece(2);
		assertEquals(2, facade.readPiece(1).getPairedPieces().size());
		assertEquals(1, facade.readPiece(3).getPairedPieces().size());
		assertEquals(1, facade.readPiece(4).getPairedPieces().size());
		assertEquals(null, facade.readPiece(2));
	}

	@Test
	@Transactional
	void searchOwnerAndPieces() {
		facade.createCar("AB123CD", "Fiat", "Panda", 1000,
				2020, 15000, 12000f, Enums.VehiclePowerSupply.DIESEL, (byte) 5, (byte) 4,
				Enums.CarType.SEDAN, "3280465826", "Luca", "Rossi");

		facade.createPiece(1, "Cilindro", 1000f, 2);
		facade.createPiece(2, "Pistone1", 200f, 2);
		facade.createPiece(3, "Pistone2", 200f, 2);
		facade.createPiece(4, "Pistone3", 200f, 2);

		facade.associatePieceToPiece(facade.readPiece(1).getId(),facade.readPiece(2).getId());
		facade.associatePieceToPiece(facade.readPiece(1).getId(),facade.readPiece(3).getId());
		facade.associatePieceToPiece(facade.readPiece(1).getId(),facade.readPiece(4).getId());

		facade.associatePieceToVehicle("AB123CD", 1);
		facade.associatePieceToVehicle("AB123CD", 2);
		facade.associatePieceToVehicle("AB123CD", 3);
		facade.associatePieceToVehicle("AB123CD", 4);

		Pair<OwnerEntity, List<PieceEntity>> pair = facade.searchOwnerAndPieces("AB123CD");
		assertEquals("3280465826", pair.getFirst().getPhoneNumber());
		assertEquals(4, pair.getSecond().size());
	}
}
