
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLLJJCKGLKCMXBd64Entity } from './dgmomglljjckglkcmxbd64entity';
import { GspUser2ad3Entity } from './gspuser2ad3entity';
import { AdministrativeInfoE194Entity } from './administrativeinfoe194entity';
import { DGMOMGLLJJCKGLSLCRKE9f8Entity } from './dgmomglljjckglslcrke9f8entity';

@NgEntity({
    originalCode: "DGMOMGLSYMPDMX",
    nodeCode: "dgmomglsympdmxs",
    allowEmpty: true
})
export class DGMOMGLSYMPDMXEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    parentID: string;

    @NgField({
        originalDataField: 'MomInventoryNumber',
        dataField: 'momInventoryNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryNumber',
    })
    momInventoryNumber: any;

    @NgField({
        originalDataField: 'MomInventoryTime',
        dataField: 'momInventoryTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryTime',
        enableTimeZone: true,
    })
    momInventoryTime: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'ProfitLossFigures',
        dataField: 'profitLossFigures',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'ProfitLossFigures',
    })
    profitLossFigures: any;

    @NgField({
        originalDataField: 'MomPhysicalInventory',
        dataField: 'momPhysicalInventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomPhysicalInventory',
    })
    momPhysicalInventory: any;

    @NgObject({
        dataField: 'momInventoryDetailsId',
        originalDataField: 'MomInventoryDetailsId',
        type: DGMOMGLLJJCKGLKCMXBd64Entity
    })
    momInventoryDetailsId: DGMOMGLLJJCKGLKCMXBd64Entity;
    @NgObject({
        dataField: 'momEmployeeId',
        originalDataField: 'MomEmployeeId',
        type: GspUser2ad3Entity
    })
    momEmployeeId: GspUser2ad3Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoE194Entity
    })
    momCreateEdit: AdministrativeInfoE194Entity;
    @NgObject({
        dataField: 'momSLCRKMX',
        originalDataField: 'MomSLCRKMX',
        type: DGMOMGLLJJCKGLSLCRKE9f8Entity
    })
    momSLCRKMX: DGMOMGLLJJCKGLSLCRKE9f8Entity;
}