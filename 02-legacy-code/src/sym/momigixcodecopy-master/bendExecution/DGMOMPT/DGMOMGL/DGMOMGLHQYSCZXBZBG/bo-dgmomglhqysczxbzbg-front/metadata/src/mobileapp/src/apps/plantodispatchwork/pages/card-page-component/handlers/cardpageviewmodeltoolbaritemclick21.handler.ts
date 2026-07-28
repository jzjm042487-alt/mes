
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { PlanToDispatchWorkMfrmControllerService as PlanToDispatchWorkMfrmControllerService1 } from '../../../services/plantodispatchwork_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'cardpageviewmodeltoolBarItemClick21'
})
export class CardpageviewmodeltoolBarItemClick21Handler extends CommandHandler {
    constructor(
        public _PlanToDispatchWorkMfrmControllerService1: PlanToDispatchWorkMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/save}', 
                '{COMMAND~/params/uuid}'
                    ];
            return this.invoke(this._PlanToDispatchWorkMfrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}