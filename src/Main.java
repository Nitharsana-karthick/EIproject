public class Main {
    public static void main(String[] args) {
        Satellite satellite = new Satellite();
        CommandInvoker invoker = new CommandInvoker();

        // Example sequence of commands
        invoker.addCommand(new RotateCommand(satellite, "South"));
        invoker.addCommand(new ActivatePanelsCommand(satellite));
        invoker.addCommand(new CollectDataCommand(satellite));
        invoker.addCommand(new DeactivatePanelsCommand(satellite));
        invoker.addCommand(new RotateCommand(satellite, "East"));

        // Execute all commands
        invoker.executeCommands();

        // Final status report
        satellite.printStatus();
    }
}
