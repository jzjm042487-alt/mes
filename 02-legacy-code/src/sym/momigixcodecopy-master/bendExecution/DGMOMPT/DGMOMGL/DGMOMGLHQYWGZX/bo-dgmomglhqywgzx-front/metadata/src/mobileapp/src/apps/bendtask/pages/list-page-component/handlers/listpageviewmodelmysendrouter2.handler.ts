
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { RouterService as RouterService1 } from '@farris/mobile-command-services';
import { BendTaskMfrmControllerService as BendTaskMfrmControllerService1 } from '../../../services/bendtask_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'listpageviewmodelmysendrouter2'
})
export class Listpageviewmodelmysendrouter2Handler extends CommandHandler {
    constructor(
        public _RouterService1: RouterService1,
        public _BendTaskMfrmControllerService1: BendTaskMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysendrouter', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/dispatcherOrderId}'
                    ];
            return this.invoke(this._BendTaskMfrmControllerService1, 'mysendrouter', args, context);
        });

        this.addTask('navigate', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/path}', 
                '{COMMAND~/params/queryParams}', 
                '{COMMAND~/params/backParams}', 
                '{COMMAND~/params/backPath}'
                    ];
            return this.invoke(this._RouterService1, 'navigate', args, context);
        });

        this.addLink('mysendrouter', 'navigate', `1==1`);
    }
}