
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { PlanToDispatchWorkMfrmControllerService as PlanToDispatchWorkMfrmControllerService1 } from '../../../services/plantodispatchwork_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'cardpageviewmodelmomCompletedQuantNoFieldValueChanged21'
})
export class CardpageviewmodelmomCompletedQuantNoFieldValueChanged21Handler extends CommandHandler {
    constructor(
        public _PlanToDispatchWorkMfrmControllerService1: PlanToDispatchWorkMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momCompletedQuantNoFieldValueChanged2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._PlanToDispatchWorkMfrmControllerService1, 'momCompletedQuantNoFieldValueChanged2', args, context);
        });

    }
}