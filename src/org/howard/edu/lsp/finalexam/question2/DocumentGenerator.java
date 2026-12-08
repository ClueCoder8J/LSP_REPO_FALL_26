package org.howard.edu.lsp.finalexam.question2;

public abstract class DocumentGenerator {

    /** Factory Method: subclasses decide which Document to create. */
    protected abstract Document createDocument();

    public String generate() {
        Document document = createDocument();
        String result = document.generate();
        DocumentRegistry.getInstance().recordDocument(); // only reached on success
        return result;
    }

    public int getDocumentCount() {
        return DocumentRegistry.getInstance().getDocumentCount();
    }
}