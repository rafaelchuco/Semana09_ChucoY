package com.example.semana09_chucoy.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bJ&\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/example/semana09_chucoy/viewmodel/InstructorViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "instructors", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/example/semana09_chucoy/data/model/Instructor;", "getInstructors", "()Lkotlinx/coroutines/flow/StateFlow;", "repository", "Lcom/example/semana09_chucoy/repository/InstructorRepository;", "deleteInstructor", "", "instructor", "insertInstructor", "apellido", "", "nombre", "horas", "", "pagoHora", "", "updateInstructor", "app_debug"})
public final class InstructorViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.semana09_chucoy.repository.InstructorRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.semana09_chucoy.data.model.Instructor>> instructors = null;
    
    public InstructorViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.semana09_chucoy.data.model.Instructor>> getInstructors() {
        return null;
    }
    
    public final void insertInstructor(@org.jetbrains.annotations.NotNull()
    java.lang.String apellido, @org.jetbrains.annotations.NotNull()
    java.lang.String nombre, int horas, double pagoHora) {
    }
    
    public final void deleteInstructor(@org.jetbrains.annotations.NotNull()
    com.example.semana09_chucoy.data.model.Instructor instructor) {
    }
    
    public final void updateInstructor(@org.jetbrains.annotations.NotNull()
    com.example.semana09_chucoy.data.model.Instructor instructor) {
    }
}