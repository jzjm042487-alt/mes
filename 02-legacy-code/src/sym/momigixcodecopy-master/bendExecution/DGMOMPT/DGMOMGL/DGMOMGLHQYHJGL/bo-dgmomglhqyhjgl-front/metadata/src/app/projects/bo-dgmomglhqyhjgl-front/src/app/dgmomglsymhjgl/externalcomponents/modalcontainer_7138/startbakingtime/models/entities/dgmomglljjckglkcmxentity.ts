
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLSLCRKCf0dEntity } from './dgmomglljjckglslcrkcf0dentity';
import { Modalcontainer7138startbakingtimeAdministrativeInfoB80cEntity } from './administrativeinfob80centity';
import { Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLCKXXF990Entity } from './dgmomglljjckglckxxf990entity';
import { Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKQXX927bEntity } from './dgmomglljjckglkqxx927bentity';
import { Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLJCSJWHCC90Entity } from './dgmomglljjckgljcsjwhcc90entity';
import { Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLHWXX8b5bEntity } from './dgmomglljjckglhwxx8b5bentity';

@NgEntity({
    originalCode: "DGMOMGLLJJCKGLKCMX",
    nodeCode: "dgmomglljjckglkcmxs"
})
export class Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKCMXEntity extends Entity {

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
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomAvailableStock',
        dataField: 'momAvailableStock',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomAvailableStock',
    })
    momAvailableStock: any;

    @NgField({
        originalDataField: 'MomOutBoundQuantity',
        dataField: 'momOutBoundQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomOutBoundQuantity',
    })
    momOutBoundQuantity: any;

    @NgField({
        originalDataField: 'MomPhysicallnventory',
        dataField: 'momPhysicallnventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomPhysicallnventory',
    })
    momPhysicallnventory: any;

    @NgField({
        originalDataField: 'MomCollectibleQuantity',
        dataField: 'momCollectibleQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomCollectibleQuantity',
    })
    momCollectibleQuantity: any;

    @NgField({
        originalDataField: 'MomBy1',
        dataField: 'momBy1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy1: string;

    @NgField({
        originalDataField: 'MomBy2',
        dataField: 'momBy2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy2: string;

    @NgField({
        originalDataField: 'MomBy3',
        dataField: 'momBy3',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy3',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy3: string;

    @NgField({
        originalDataField: 'MomBy4',
        dataField: 'momBy4',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy4',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy4: string;

    @NgField({
        originalDataField: 'MomBy5',
        dataField: 'momBy5',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy5',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy5: string;

    @NgField({
        originalDataField: 'MomBy6',
        dataField: 'momBy6',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy6',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy6: string;

    @NgField({
        originalDataField: 'MomBy7',
        dataField: 'momBy7',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy7',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy7: string;

    @NgField({
        originalDataField: 'MomBy8',
        dataField: 'momBy8',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy8',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy8: string;

    @NgField({
        originalDataField: 'MomBy9',
        dataField: 'momBy9',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy9',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy9: string;

    @NgField({
        originalDataField: 'MomBy10',
        dataField: 'momBy10',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy10',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy10: string;

    @NgField({
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlsAbandon',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlsAbandon: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'Workshopld',
        dataField: 'workshopld',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Workshopld',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    workshopld: string;

    @NgField({
        originalDataField: 'MomStartBakingTime',
        dataField: 'momStartBakingTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomStartBakingTime',
        enableTimeZone: true,
    })
    momStartBakingTime: string;

    @NgField({
        originalDataField: 'MomEndBakingTime',
        dataField: 'momEndBakingTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomEndBakingTime',
        enableTimeZone: true,
    })
    momEndBakingTime: string;

    @NgField({
        originalDataField: 'MomInspectionCode',
        dataField: 'momInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInspectionCode: string;

    @NgField({
        originalDataField: 'MomPeriodValidity',
        dataField: 'momPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomPeriodValidity',
        enableTimeZone: true,
    })
    momPeriodValidity: string;

    @NgObject({
        dataField: 'momlnOrOutBoundId',
        originalDataField: 'MomlnOrOutBoundId',
        type: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLSLCRKCf0dEntity
    })
    momlnOrOutBoundId: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLSLCRKCf0dEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer7138startbakingtimeAdministrativeInfoB80cEntity
    })
    momCreateEdit: Modalcontainer7138startbakingtimeAdministrativeInfoB80cEntity;
    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLCKXXF990Entity
    })
    momWarehouseId: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLCKXXF990Entity;
    @NgObject({
        dataField: 'momReservoirAreaId',
        originalDataField: 'MomReservoirAreaId',
        type: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKQXX927bEntity
    })
    momReservoirAreaId: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKQXX927bEntity;
    @NgObject({
        dataField: 'momMaterialId',
        originalDataField: 'MomMaterialId',
        type: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLJCSJWHCC90Entity
    })
    momMaterialId: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLJCSJWHCC90Entity;
    @NgObject({
        dataField: 'momGoodsAllocationId',
        originalDataField: 'MomGoodsAllocationId',
        type: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLHWXX8b5bEntity
    })
    momGoodsAllocationId: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLHWXX8b5bEntity;
}