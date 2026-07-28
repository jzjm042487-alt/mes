
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { CreateDataService as CreateDataService1 } from '@farris/mobile-command-services';
import { WarehousingPreviewMfrmControllerService as WarehousingPreviewMfrmControllerService1 } from '../../../services/warehousingpreview_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'cardpageviewmodeltakeData1'
})
export class CardpageviewmodeltakeData1Handler extends CommandHandler {
    constructor(
        public _CreateDataService1: CreateDataService1,
        public _WarehousingPreviewMfrmControllerService1: WarehousingPreviewMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('create', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._CreateDataService1, 'create', args, context);
        });

        this.addTask('takeData', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._WarehousingPreviewMfrmControllerService1, 'takeData', args, context);
        });

        this.addLink('create', 'takeData', `1==1`);
    }
}