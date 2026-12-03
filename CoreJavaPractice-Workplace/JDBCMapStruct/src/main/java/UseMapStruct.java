import org.mapstruct.factory.Mappers;

import com.cts.dto.UserDTO;
import com.cts.mapper.UserMapper;
import com.cts.model.User;

public class UseMapStruct {
	
	public static void main( String[] args ) {
		
		User user = new User( 1, "Malcolm", "LastName", "123@numbers.edu" );
		
		// Get Mapper instance
		// Mappers.getMapper(UserMapper.class)	Gets the generated mapper implementation
		UserMapper mapper = Mappers.getMapper( UserMapper.class );
		
		// Maps User -> UserDTO with auto-generated implementation
		UserDTO udto = mapper.toDto( user );
		System.out.println( udto );
		
		// Re-maps UserDTO -> User 
		User remapped = mapper.toEntity( udto );
		System.out.println( "\n" + remapped );
		
		Mappers.getMapperClass( UserMapper.class );
		
	}
	
}
