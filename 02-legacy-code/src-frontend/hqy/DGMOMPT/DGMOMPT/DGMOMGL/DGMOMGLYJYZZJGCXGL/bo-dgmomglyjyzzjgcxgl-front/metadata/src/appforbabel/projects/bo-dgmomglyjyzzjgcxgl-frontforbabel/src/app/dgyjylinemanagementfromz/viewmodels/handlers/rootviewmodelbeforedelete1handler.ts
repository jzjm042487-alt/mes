
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DataGridService as DataGridService1 } from '@farris/command-services';
import { ListDataService as ListDataService1 } from '@farris/command-services';
import { DgYjylineManagementFromZFrmControllerService as DgYjylineManagementFromZFrmControllerService1 } from '../../services/dgyjylinemanagementfromz_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelbeforeDelete1'
})
export class rootviewmodelbeforeDelete1Handler extends CommandHandler {
    constructor(
        public _DataGridService1: DataGridService1,
        public _ListDataService1: ListDataService1,
        public _DgYjylineManagementFromZFrmControllerService1: DgYjylineManagementFromZFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('beforeDelete', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/selectid}'
                    ];
            return this.invoke(this._DgYjylineManagementFromZFrmControllerService1, 'beforeDelete', args, context);
        });

        this.addTask('removeRows', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ids}', 
                '{COMMAND~/params/successMsg}'
                    ];
            return this.invoke(this._ListDataService1, 'removeRows', args, context);
        });

        this.addTask('uncheckDeletedRows', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/uncheckDeletedRows_ids}'
                    ];
            return this.invoke(this._DataGridService1, 'uncheckDeletedRows', args, context);
        });

        this.addTask('refreshAfterRemoving', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/refreshCommandName}', 
                '{COMMAND~/params/refreshCommandFrameId}'
                    ];
            return this.invoke(this._ListDataService1, 'refreshAfterRemoving', args, context);
        });

        this.addLink('beforeDelete', 'removeRows', `1==1`);
        this.addLink('removeRows', 'uncheckDeletedRows', `1==1`);
        this.addLink('uncheckDeletedRows', 'refreshAfterRemoving', `1==1`);
    }
}