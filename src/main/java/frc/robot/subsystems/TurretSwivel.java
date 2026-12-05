package frc.robot.subsystems;

import frc.robot.subsystems.template.TemplateSubsystem;

public class TurretSwivel extends TemplateSubsystem {
    private double lowerAngleBound = 0;
    private double upperAngleBound = 313;
    private double maxAngleTolerance = 2;
    private double maxVelocityTolerance = 3;

    public TurretSwivel(String name, int motorID, SubsystemMode mode, double defaultValue, boolean useSubsystem) {
        super(name, motorID, mode, defaultValue, useSubsystem);
        this.lowerAngleBound = defaultValue;
        this.upperAngleBound = defaultValue;
        this.maxAngleTolerance = defaultValue;
        this.maxVelocityTolerance = defaultValue;
    }

    public boolean isReadyToShoot(NerdDrivetrain drivetrain){
        if ((this.getCurrentVelocity() > maxVelocityTolerance) || !(isValueWithinTolerance(maxAngleTolerance)) || (drivetrain.getRotationalVelocity() > maxVelocityTolerance)) {
            return false;
        } else {
            return true;
        }
    }

    public void goToAngle(double desiredValue) {
        if ((this.getDesiredValue() < lowerAngleBound) || (this.getDesiredValue()) > upperAngleBound) {
            return;
        } else {
            setDesiredValue(desiredValue);
        }
    }
}