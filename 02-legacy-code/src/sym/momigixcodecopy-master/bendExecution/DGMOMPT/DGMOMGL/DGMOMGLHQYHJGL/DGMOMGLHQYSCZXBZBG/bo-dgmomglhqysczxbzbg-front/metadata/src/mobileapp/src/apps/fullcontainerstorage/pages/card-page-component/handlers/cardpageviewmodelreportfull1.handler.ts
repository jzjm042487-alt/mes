
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { FullContainerStorageMfrmControllerService as FullContainerStorageMfrmControllerService1 } from '../../../services/fullcontainerstorage_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'cardpageviewmodelreportFull1'
})
export class CardpageviewmodelreportFull1Handler extends CommandHandler {
    constructor(
        public _FullContainerStorageMfrmControllerService1: FullContainerStorageMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('reportFull', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._FullContainerStorageMfrmControllerService1, 'reportFull', args, context);
        });

    }
}