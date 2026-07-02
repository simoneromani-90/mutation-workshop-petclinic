package com.ing.workshop.petclinic.owner;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PetControllerTest {

	private final OwnerRepository ownerRepository = mock(OwnerRepository.class);

	private final PetTypeRepository petTypeRepository = mock(PetTypeRepository.class);

	private final PetController controller = new PetController(ownerRepository, petTypeRepository);

	@ParameterizedTest
	@NullAndEmptySource
	void populatePetTypeNullEmpty(List<PetType> petTypes) {
		when(petTypeRepository.findPetTypes()).thenReturn(petTypes);
		Collection<PetType> result = controller.populatePetTypes();
		assertThat(result).isEmpty();
	}

	@Test
	void populatePetType() {
		final PetType expected = new PetType();
		when(petTypeRepository.findPetTypes()).thenReturn(Collections.singletonList(expected));
		final Collection<PetType> petTypes = controller.populatePetTypes();
		assertThat(petTypes).contains(expected);
	}

}
