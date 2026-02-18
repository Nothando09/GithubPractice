public interface Printable {
    // Marker interface - no methods, just marks/tags a class
    // Empty interface - used for marking/tagging
}

interface Deletable {
    // Another marker interface
}

class Document implements Printable, Deletable {
    private String content;
    
    public Document(String content) {
        this.content = content;
    }
    
    public void processDocument() {
        // Check if document can be printed
        if (this instanceof Printable) {
            System.out.println("Document can be printed: " + content);
        }
        
        // Check if document can be deleted
        if (this instanceof Deletable) {
            System.out.println("Document can be deleted");
        }
    }
}


