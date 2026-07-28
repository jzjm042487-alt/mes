
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLSYMRCLLCMXBEntity } from './dgmomglsymrcllcmxbentity';
import { DGMOMGLSYMRCLLCZCBEntity } from './dgmomglsymrcllczcbentity';
import { GspUser7c23Entity } from './gspuser7c23entity';
import { DGMOMGLSYMXTSJSBTZAee7Entity } from './dgmomglsymxtsjsbtzaee7entity';
import { AdministrativeInfoA183Entity } from './administrativeinfoa183entity';
import { GspUser9abdEntity } from './gspuser9abdentity';
import { GCJMSYMGCGL91edEntity } from './gcjmsymgcgl91edentity';

@NgEntity({
    originalCode: "DGMOMGLSYMRCLLCB",
    nodeCode: "dgmomglsymrcllcbs",
    allowEmpty: true
})
export class DGMOMGLSYMRCLLCBEntity extends Entity {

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
        originalDataField: 'MomHeatTreatmentMethod',
        dataField: 'momHeatTreatmentMethod',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomHeatTreatmentMethod',
    })
    momHeatTreatmentMethod: any;

    @NgField({
        originalDataField: 'MomHeatTreatmentTime',
        dataField: 'momHeatTreatmentTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomHeatTreatmentTime',
        enableTimeZone: true,
    })
    momHeatTreatmentTime: string;

    @NgField({
        originalDataField: 'MomFurnaceBatch',
        dataField: 'momFurnaceBatch',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFurnaceBatch',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFurnaceBatch: string;

    @NgField({
        originalDataField: 'MomHeatTreatmentStatus',
        dataField: 'momHeatTreatmentStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomHeatTreatmentStatus',
    })
    momHeatTreatmentStatus: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomStandardCardId',
        dataField: 'momStandardCardId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStandardCardId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momStandardCardId: string;

    @NgField({
        originalDataField: 'MomCompleteTime',
        dataField: 'momCompleteTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomCompleteTime',
        enableTimeZone: true,
    })
    momCompleteTime: string;

    @NgField({
        originalDataField: 'MomQCTaskID',
        dataField: 'momQCTaskID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomQCTaskID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momQCTaskID: string;

    @NgField({
        originalDataField: 'MomBWTemperature',
        dataField: 'momBWTemperature',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBWTemperature',
    })
    momBWTemperature: any;

    @NgField({
        originalDataField: 'MomBWTime',
        dataField: 'momBWTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBWTime',
    })
    momBWTime: any;

    @NgField({
        originalDataField: 'MomCoolMethod',
        dataField: 'momCoolMethod',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomCoolMethod',
    })
    momCoolMethod: any;

    @NgField({
        originalDataField: 'MomQCTaskIDZJ',
        dataField: 'momQCTaskIDZJ',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomQCTaskIDZJ',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momQCTaskIDZJ: string;

    @NgList({
        dataField: 'dgmomglsymrcllcmxbs',
        originalDataField: '',
        type: DGMOMGLSYMRCLLCMXBEntity

    })

    dgmomglsymrcllcmxbs: EntityList<DGMOMGLSYMRCLLCMXBEntity>;
    @NgList({
        dataField: 'dgmomglsymrcllczcbs',
        originalDataField: '',
        type: DGMOMGLSYMRCLLCZCBEntity

    })

    dgmomglsymrcllczcbs: EntityList<DGMOMGLSYMRCLLCZCBEntity>;
    @NgObject({
        dataField: 'momEmployeeId',
        originalDataField: 'MomEmployeeId',
        type: GspUser7c23Entity
    })
    momEmployeeId: GspUser7c23Entity;
    @NgObject({
        dataField: 'momEquipmentId',
        originalDataField: 'MomEquipmentId',
        type: DGMOMGLSYMXTSJSBTZAee7Entity
    })
    momEquipmentId: DGMOMGLSYMXTSJSBTZAee7Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoA183Entity
    })
    momCreateEdit: AdministrativeInfoA183Entity;
    @NgObject({
        dataField: 'momCompleteEmployeeId',
        originalDataField: 'MomCompleteEmployeeId',
        type: GspUser9abdEntity
    })
    momCompleteEmployeeId: GspUser9abdEntity;
    @NgObject({
        dataField: 'momWorkShopId',
        originalDataField: 'MomWorkShopId',
        type: GCJMSYMGCGL91edEntity
    })
    momWorkShopId: GCJMSYMGCGL91edEntity;
}