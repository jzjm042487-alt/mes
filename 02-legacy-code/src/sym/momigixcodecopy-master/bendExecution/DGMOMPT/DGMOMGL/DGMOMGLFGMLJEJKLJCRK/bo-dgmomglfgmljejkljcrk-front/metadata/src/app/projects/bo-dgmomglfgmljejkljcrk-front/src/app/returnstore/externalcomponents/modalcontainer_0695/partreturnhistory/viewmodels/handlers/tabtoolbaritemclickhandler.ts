
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PartReturnhistoryFrmControllerService as PartReturnhistoryFrmControllerService1 } from '../../services/partreturnhistory_frm_controller';
import { CardDataService as CardDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'tabToolbarItemClick'
})
export class Modalcontainer0695partreturnhistorytabToolbarItemClickHandler extends CommandHandler {
    constructor(
        public _PartReturnhistoryFrmControllerService1: PartReturnhistoryFrmControllerService1,
        public _CardDataService1: CardDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('tabToolbarItemClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainid}'
                    ];
            return this.invoke(this._PartReturnhistoryFrmControllerService1, 'tabToolbarItemClick', args, context);
        });

        this.addTask('update', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._CardDataService1, 'update', args, context);
        });

        this.addLink('tabToolbarItemClick', 'update', `1==1`);
    }
}