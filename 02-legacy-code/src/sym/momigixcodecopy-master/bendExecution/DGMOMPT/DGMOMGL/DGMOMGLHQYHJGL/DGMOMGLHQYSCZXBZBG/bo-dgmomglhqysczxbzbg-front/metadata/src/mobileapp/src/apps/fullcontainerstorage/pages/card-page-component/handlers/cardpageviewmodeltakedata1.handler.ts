
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { FullContainerStorageMfrmControllerService as FullContainerStorageMfrmControllerService1 } from '../../../services/fullcontainerstorage_mfrm_controller';
import { CreateDataService as CreateDataService1 } from '@farris/mobile-command-services';

@CommandHandlerMeta({
    commandName: 'cardpageviewmodeltakeData1'
})
export class CardpageviewmodeltakeData1Handler extends CommandHandler {
    constructor(
        public _FullContainerStorageMfrmControllerService1: FullContainerStorageMfrmControllerService1,
        public _CreateDataService1: CreateDataService1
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
            return this.invoke(this._FullContainerStorageMfrmControllerService1, 'takeData', args, context);
        });

        this.addLink('create', 'takeData', `1==1`);
    }
}