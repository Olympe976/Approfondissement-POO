package sn.ucad.esp.glsi.notes;

public class NoteInvalideException extends Exception{
    private final double note;

    public NoteInvalideException(double note){
        super(note + " n'est pas une note valide: elle doit être comprise entre 0 et 20");
        this.note = note;
    }

    public double getNote(){
        return this.note;
    }

}
