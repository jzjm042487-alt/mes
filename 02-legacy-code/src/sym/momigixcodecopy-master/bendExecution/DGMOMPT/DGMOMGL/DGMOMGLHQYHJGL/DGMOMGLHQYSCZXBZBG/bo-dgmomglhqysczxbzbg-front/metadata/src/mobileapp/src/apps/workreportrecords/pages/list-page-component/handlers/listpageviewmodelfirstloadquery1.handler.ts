
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';


@CommandHandlerMeta({
    commandName: 'listpageviewmodelfirstloadquery1'
})
export class Listpageviewmodelfirstloadquery1Handler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}