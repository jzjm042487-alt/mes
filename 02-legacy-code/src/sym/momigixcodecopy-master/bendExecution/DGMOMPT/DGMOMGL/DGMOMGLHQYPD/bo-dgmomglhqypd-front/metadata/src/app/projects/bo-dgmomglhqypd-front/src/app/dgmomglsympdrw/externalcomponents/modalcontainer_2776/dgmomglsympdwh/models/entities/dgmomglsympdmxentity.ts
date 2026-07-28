
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLKCMXBd64Entity } from './dgmomglljjckglkcmxbd64entity';
import { Modalcontainer2776dgmomglsympdwhGspUser2ad3Entity } from './gspuser2ad3entity';
import { Modalcontainer2776dgmomglsympdwhAdministrativeInfo1f8cEntity } from './administrativeinfo1f8centity';
import { Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLSLCRKE9f8Entity } from './dgmomglljjckglslcrke9f8entity';

@NgEntity({
    originalCode: "DGMOMGLSYMPDMX",
    nodeCode: "dgmomglsympdmxs"
})
export class Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDMXEntity extends Entity {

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
        type: Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLKCMXBd64Entity
    })
    momInventoryDetailsId: Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLKCMXBd64Entity;
    @NgObject({
        dataField: 'momEmployeeId',
        originalDataField: 'MomEmployeeId',
        type: Modalcontainer2776dgmomglsympdwhGspUser2ad3Entity
    })
    momEmployeeId: Modalcontainer2776dgmomglsympdwhGspUser2ad3Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer2776dgmomglsympdwhAdministrativeInfo1f8cEntity
    })
    momCreateEdit: Modalcontainer2776dgmomglsympdwhAdministrativeInfo1f8cEntity;
    @NgObject({
        dataField: 'momSLCRKMX',
        originalDataField: 'MomSLCRKMX',
        type: Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLSLCRKE9f8Entity
    })
    momSLCRKMX: Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLSLCRKE9f8Entity;
}