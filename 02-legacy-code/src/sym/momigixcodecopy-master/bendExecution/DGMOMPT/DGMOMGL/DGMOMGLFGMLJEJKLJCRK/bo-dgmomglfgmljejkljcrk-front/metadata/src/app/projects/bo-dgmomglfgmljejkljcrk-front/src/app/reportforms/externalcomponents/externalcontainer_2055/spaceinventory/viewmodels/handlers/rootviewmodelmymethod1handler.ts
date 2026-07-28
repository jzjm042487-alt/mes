
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { SpaceInventoryFrmControllerService as SpaceInventoryFrmControllerService1 } from '../../services/spaceinventory_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod1'
})
export class Externalcontainer2055spaceinventoryrootviewmodelmymethod1Handler extends CommandHandler {
    constructor(
        public _SpaceInventoryFrmControllerService1: SpaceInventoryFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._SpaceInventoryFrmControllerService1, 'mymethod', args, context);
        });

    }
}