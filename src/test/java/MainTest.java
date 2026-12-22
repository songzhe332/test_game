import com.game.archive.Archive;
import com.game.registry.boot.Entities;
import com.game.func.Command;
import com.game.item.divine.DeerBowlDamageMachine;
import com.game.item.entity.DeerBowlDamageMachineEntity;
import com.game.server.GameRoll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MainTest {
    @Test
    public void test() {
        //在此处测试
    }

    @Test
    public void testArchive() {
        Archive archive = new Archive();
        archive.showEntityArchive("cow", 20);
    }

    @Test
    public void testCommand(){
        //new GameRoll();
        new Entities().summon();
        Assertions.assertThrows(NullPointerException.class,() -> new Command().handlePreCommand("show_archive man]"),"无法在未创建GameRoll实例时使用show_archive");
    }

    @Test
    public void testDeerBowl(){
        GameRoll gameRoll = new GameRoll();
        GameRoll.getItems().add(new DeerBowlDamageMachine("deer_bowl_machine",new DeerBowlDamageMachineEntity("test")));
        gameRoll.tickDivine();
    }

    @Test
    public void testInterpreter(){
        Command command = new Command();
        command.handlePreCommand("test create_item COKE coke true true]");
        command.handlePreCommand("get_interpreter]");
        command.handlePreCommand("interpret interpreter coke]");
        command.handlePreCommand("interpret interpreter blah]");
        command.handlePreCommand("interpret interpreter true]");
    }
}
