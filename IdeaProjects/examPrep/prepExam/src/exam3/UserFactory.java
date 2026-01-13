package exam3;
public class UserFactory {

    public static User create(String type, String u, String p)
            throws CredentialsException {

        if (type.equals("LIBRARIAN")) {
            if (!u.startsWith("lib_") || u.length() < 5 || p.length() < 8)
                throw new CredentialsException("Invalid librarian data");
            return new Librarian(u, p);
        }

        if (type.equals("READER")) {
            if (!u.contains("@") || p.length() < 6)
                throw new CredentialsException("Invalid reader data");
            return new Reader(u, p);
        }

        if (type.equals("AUTHOR")) {
            for (char c : u.toCharArray())
                if (!Character.isLetter(c))
                    throw new CredentialsException("Invalid author username");
            if (u.length() < 3 || p.length() < 8)
                throw new CredentialsException("Invalid author data");
            return new Author(u, p);
        }

        throw new CredentialsException("Unknown type");
    }
}


