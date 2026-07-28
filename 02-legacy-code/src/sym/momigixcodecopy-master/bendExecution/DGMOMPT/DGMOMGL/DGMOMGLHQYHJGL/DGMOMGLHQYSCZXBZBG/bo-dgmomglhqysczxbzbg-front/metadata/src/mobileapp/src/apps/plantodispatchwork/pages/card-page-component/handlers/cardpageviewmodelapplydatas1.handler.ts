
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { PlanToDispatchWorkMfrmControllerService as PlanToDispatchWorkMfrmControllerService1 } from '../../../services/plantodispatchwork_mfrm_controller';
import { CreateDataService as CreateDataService1 } from '@farris/mobile-command-services';

@CommandHandlerMeta({
    commandName: 'cardpageviewmodelapplyDatas1'
})
export class CardpageviewmodelapplyDatas1Handler extends CommandHandler {
    constructor(
        public _PlanToDispatchWorkMfrmControllerService1: PlanToDispatchWorkMfrmControllerService1,
        public _CreateDataService1: CreateDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('create', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._CreateDataService1, 'create', args, context);
        });

        this.addTask('applyDatas', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._PlanToDispatchWorkMfrmControllerService1, 'applyDatas', args, context);
        });

        this.addLink('create', 'applyDatas', `1==1`);
    }
}